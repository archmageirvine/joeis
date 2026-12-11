package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A228612 Number of (possibly overlapping) occurrences of the subword given by the binary expansion of n in all binary words of length n.
 * @author Gregory Morse
 */
public class A228612 extends Sequence0 {

  /** Construct the sequence. */
  public A228612() {
    super();
  }

  private int mN = -1;

  @Override
  public Z next() {
    final int free = ++mN - Integer.toBinaryString(mN).length();
    return free < 0 ? Z.ZERO : Z.ONE.shiftLeft(free).multiply(free + 1);
  }
}
