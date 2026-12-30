package irvine.oeis.a099;

import irvine.math.cr.CR;

/**
 * A099970 Write 1/e as a binary fraction; read this from left to right and whenever a 1 appears, note the integer formed by reading leftwards from that 1. Then convert those integers from binary into decimal numbers.
 * @author Gregory Morse
 */
public class A099970 extends A099969 {

  /** Construct the sequence. */
  public A099970() {
    super(CR.TWO.divide(CR.E));
  }
}
