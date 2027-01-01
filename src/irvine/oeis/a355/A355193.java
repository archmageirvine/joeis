package irvine.oeis.a355;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;

/**
 * A355193 Number of partitions of n that contain at least one odd prime as a part.
 * @author Gregory Morse
 */
public class A355193 extends Combiner {

  /** Construct the sequence. */
  public A355193() {
    super(0, new A000041(), new A355195(), SUBTRACT);
  }
}
