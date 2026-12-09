package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A106505 Ordered and uniqued length of side common to the two angles, one being the double of the other, of a primitive integer-sided triangle.
 * primitive integer-sided triangle.
 * @author Gregory Morse
 */
public class A106505 extends FilterSequence {

  /** Construct the sequence. */
  public A106505() {
    super(1, new A000027(), n -> n.compareTo(Z.FIVE) >= 0 && n.isOdd()
      || n.compareTo(Z.valueOf(16)) >= 0 && n.mod(8) == 0);
  }
}
