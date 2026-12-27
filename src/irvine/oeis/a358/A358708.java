package irvine.oeis.a358;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A358708 Starting from 1, successively take the smallest "Choix de Bruxelles" (A323286) which is not already in the sequence.
 * @author Georg Fischer, Gregory Morse
 */
public class A358708 extends FiniteSequence {

  /** Construct the sequence. */
  public A358708() {
    super(0, FINITE, new Z[0]);
    final Set<Z> seen = new HashSet<>();
    Z t = Z.ONE;
    while (t != null) {
      add(t);
      seen.add(t);
      final String s = t.toString();
      final TreeSet<Z> choices = new TreeSet<>();
      for (int i = 0; i < s.length(); ++i) {
        if (s.charAt(i) != '0') {
          for (int j = i + 1; j <= s.length(); ++j) {
            final Z part = new Z(s.substring(i, j));
            choices.add(new Z(s.substring(0, i) + part.multiply2() + s.substring(j)));
            if (part.isEven()) {
              choices.add(new Z(s.substring(0, i) + part.divide2() + s.substring(j)));
            }
          }
        }
      }
      choices.removeAll(seen);
      t = choices.pollFirst();
    }
  }
}
