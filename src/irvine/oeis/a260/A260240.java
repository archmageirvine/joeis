package irvine.oeis.a260;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A260240 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000101 or 00001001.
 * 00000101 or 00001001.
 * @author Gregory Morse
 */
public class A260240 extends LambdaSequence {

  /** Construct the sequence. */
  public A260240() {
    super(1, new PerimeterPatternGrid("00000001", "00000101", "00001001")::square);
  }
}
