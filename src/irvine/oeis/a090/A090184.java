package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.a003.A003586;
import irvine.oeis.a008.A008615;

/**
 * A090184 Number of partitions of the n-th 3-smooth number into parts 2 and 3.
 * @author Gregory Morse
 */
public class A090184 extends A003586 {

  private final A008615 mSeq = new A008615();

  @Override
  public Z next() {
    return mSeq.a(super.next().add(2));
  }
}
