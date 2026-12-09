package irvine.oeis.a259;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PerimeterPatternGrid;

/**
 * A259954 Number of (n+2)X(n+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000000 00000001 or 00001001.
 * 00000001 or 00001001.
 * @author Gregory Morse
 */
public class A259954 extends LambdaSequence {

  /** Construct the sequence. */
  public A259954() {
    super(1, new PerimeterPatternGrid("00000000", "00000001", "00001001")::square);
  }
}
