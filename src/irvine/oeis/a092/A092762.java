package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.a000.A000142;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A092762 Least number whose binary representation is not contained in that of n!.
 * @author Gregory Morse
 */
public class A092762 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A092762() {
    super(1, new A000142().skip(1), n -> {
      final String s = n.toString(2);
      long k = 1;
      while (s.contains(Long.toBinaryString(k))) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
