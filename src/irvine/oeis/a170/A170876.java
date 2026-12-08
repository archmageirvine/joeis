package irvine.oeis.a170;

import irvine.oeis.SpatialToothpickSequence;

/**
 * A170876 Number of toothpicks after n stages of 3-D toothpick structure defined in Comments.
 * @author Gregory Morse
 */
public class A170876 extends SpatialToothpickSequence {

  /** Construct the sequence. */
  public A170876() {
    super(Mode.STICKS, Growth.PAIRED);
  }
}
