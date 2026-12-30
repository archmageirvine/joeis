package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimorialClassReversal;

/**
 * A338835 a(n) is the greatest number not yet in the sequence with the same number of digits and the same sum of digits as n in primorial base.
 * @author Gregory Morse
 */
public class A338835 extends PrimorialClassReversal {

  /** Construct the sequence. */
  public A338835() {
    super(digits -> digits.stream().reduce(Z.ZERO, Z::add));
  }
}
