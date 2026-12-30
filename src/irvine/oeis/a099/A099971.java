package irvine.oeis.a099;

import irvine.math.cr.CR;

/**
 * A099971 Write (sqrt(5)-1)/2 as a binary fraction; read this from left to right and whenever a 1 appears, note the integer formed by reading leftwards from that 1.
 * @author Gregory Morse
 */
public class A099971 extends A099969 {

  /** Construct the sequence. */
  public A099971() {
    super(CR.PHI.inverse());
  }
}
