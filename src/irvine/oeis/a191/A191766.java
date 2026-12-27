package irvine.oeis.a191;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a001.A001481;
import irvine.oeis.a020.A020756;

/**
 * A191766 Integers that are a sum of two triangular numbers and also the sum of two square numbers (including zeros).
 * @author Gregory Morse
 */
public class A191766 extends IntersectionSequence {

  /** Construct the sequence. */
  public A191766() {
    super(new A020756(), new A001481());
  }
}
