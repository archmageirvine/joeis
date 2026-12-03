package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.a003.A003586;

/**
 * A117220 Number of partitions of 3-smooth numbers into parts not greater than 3.
 * @author Gregory Morse
 */
public class A117220 extends A003586 {

  @Override
  public Z next() {
    return super.next().add(3).square().add(6).divide(12);
  }
}
