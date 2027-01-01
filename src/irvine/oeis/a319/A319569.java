package irvine.oeis.a319;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A319569 Given the two curves y = exp(-x) and y = 2/(exp(x) + exp(x/2)), draw a line tangent to both. This sequence is the decimal expansion of the x-coordinate of the point at which the line touches y = exp(-x).
 * @author Gregory Morse
 */
public class A319569 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A319569() {
    super(0, A319568.H.subtract(new A319568().getCR()));
  }
}
