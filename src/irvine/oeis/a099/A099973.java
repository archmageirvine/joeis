package irvine.oeis.a099;

import irvine.math.cr.CR;

/**
 * A099973 Write Euler's constant gamma as a binary fraction; read this from left to right and whenever a 1 appears, note the integer formed by reading leftwards from that 1.
 * @author Gregory Morse
 */
public class A099973 extends A099969 {

  /** Construct the sequence. */
  public A099973() {
    super(CR.GAMMA);
  }
}
