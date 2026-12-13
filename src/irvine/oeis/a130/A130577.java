package irvine.oeis.a130;

import irvine.oeis.RecordPositionSequence;

/**
 * A130577 Where record values occur in A130571.
 * @author Gregory Morse
 */
public class A130577 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A130577() {
    super(0, new A130571(), 0, false);
  }
}
