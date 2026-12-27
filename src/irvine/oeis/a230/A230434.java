package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a018.A018226;

import java.util.TreeSet;

/**
 * A230434 Magic numbers of nucleons. Another version of A018226, with 34 inserted.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A230434 extends FiniteSequence {

  private static TreeSet<Z> terms() {
    final TreeSet<Z> terms = new TreeSet<>();
    final A018226 seq = new A018226();
    Z t;
    while ((t = seq.next()) != null) {
      terms.add(t);
    }
    terms.add(Z.valueOf(34));
    return terms;
  }

  /** Construct the sequence. */
  public A230434() {
    super(1, FINITE, terms());
  }
}
