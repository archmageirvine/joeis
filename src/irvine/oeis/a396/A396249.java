package irvine.oeis.a396;

import irvine.oeis.a351.A351003;

/**
 * A396249 Number of strict partitions of n such that the difference between two adjacent parts is at most 2.
 * @author Gregory Morse
 */
public class A396249 extends A351003 {

  /** Construct the sequence. */
  public A396249() {
    super(Gap.ONE_OR_TWO, Gap.ONE_OR_TWO, Length.ALL);
  }
}
