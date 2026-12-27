package irvine.oeis.a180;

import irvine.oeis.a047.A047701;

/**
 * A180968 The only integers that cannot be partitioned into a sum of six positive squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A180968 extends A047701 {

  /** Construct the sequence. */
  public A180968() {
    super(6, false, false, 34); // Add one to any sum of five positive squares.
  }
}
