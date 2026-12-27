package irvine.oeis.a159;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A159452 Numbers containing no smaller numbers when written as English number names.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A159452 extends FiniteSequence {

  /** Construct the sequence. */
  public A159452() {
    super(1, FINITE, new Z[0]);
    // Every larger name starts with a smaller number.
    final ArrayList<String> minimal = new ArrayList<>();
    for (int n = 0; n < 100; ++n) {
      final String name = English.SINGLETON.toRawText(n);
      if (minimal.stream().noneMatch(name::contains)) {
        minimal.add(name);
        add(Z.valueOf(n));
      }
    }
  }
}
