package irvine.oeis.a099;

import irvine.math.cr.CR;

/**
 * A099972 Write 1/sqrt(2) as a binary fraction; read this from left to right and whenever a 1 appears, note the integer formed by reading leftwards from that 1.
 * @author Gregory Morse
 */
public class A099972 extends A099969 {

  /** Construct the sequence. */
  public A099972() {
    super(CR.SQRT2.inverse());
  }
}
