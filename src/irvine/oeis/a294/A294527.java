package irvine.oeis.a294;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000957;

/**
 * A294527 Number of Dyck paths of length 2n with exactly 2 hills.
 * @author Gregory Morse
 */
public class A294527 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A294527() {
    super(0, new ConvolutionSequence(0, new A000957()), new A000957().skip(1));
  }
}
