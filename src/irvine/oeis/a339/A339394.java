package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A339394 Sum over all partitions of n of the LCM of the number of parts and the number of distinct parts.
 * @author Gregory Morse
 */
public class A339394 extends A339312 {

  /** Construct the sequence. */
  public A339394() {
    super(0, Z.ZERO, Functions.LCM::l);
  }
}
