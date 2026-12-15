package irvine.oeis.a367;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A367912
 * @author Gregory Morse
 */
public class A367912 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367912() {
    super(Family::representativeMultisets);
  }
}
