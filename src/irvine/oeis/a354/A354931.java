package irvine.oeis.a354;

import irvine.oeis.InverseSequence;
import irvine.oeis.a345.A345992;

/**
 * A354931 a(n) = the least k for which A345992(k) = n.
 * @author Gregory Morse
 */
public class A354931 extends InverseSequence {

  /** Construct the sequence. */
  public A354931() {
    super(1, new A345992());
  }
}
