package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a265.A265640;

/**
 * A376715 Composite numbers in A265640.
 * @author Gregory Morse
 */
public class A376715 extends FilterSequence {

  /** Construct the sequence. */
  public A376715() {
    super(1, new A265640(), n -> n.compareTo(Z.ONE) > 0 && !n.isProbablePrime());
  }
}
