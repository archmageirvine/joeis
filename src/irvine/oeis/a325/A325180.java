package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A325180 Heinz number of integer partitions such that the difference between the length of the minimal square containing and the maximal square contained in the Young diagram is 2.
 * @author Gregory Morse
 */
public class A325180 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A325180() {
    super(1, new A325178(), Z.TWO::equals);
  }
}
