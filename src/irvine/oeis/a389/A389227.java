package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a126.A126706;

/**
 * A389227 Numbers in A126706 that are less than the square of their squarefree kernel.
 * @author Gregory Morse
 */
public class A389227 extends FilterSequence {

  /** Construct the sequence. */
  public A389227() {
    super(1, new A126706(), n -> Functions.RAD.z(n).square().compareTo(n) > 0);
  }
}
