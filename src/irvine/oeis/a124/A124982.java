package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000161;

/**
 * A124982 Nonprime numbers with a unique partition as a sum of 2 squares x^2 + y^2.
 * @author Gregory Morse
 */
public class A124982 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A124982() {
    super(1, 0, new A000161(), (n, v) -> Z.ONE.equals(v) && !Z.valueOf(n).isProbablePrime());
  }
}
