package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260759 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000011 or 00010011.
 * 00000011 or 00010011.
 * @author Gregory Morse
 */
public class A260759 extends LambdaSequence {

  /** Construct the sequence. */
  public A260759() {
    super(1, new PerimeterPatternGrid("00000001", "00000011", "00010011")::square);
  }
}
