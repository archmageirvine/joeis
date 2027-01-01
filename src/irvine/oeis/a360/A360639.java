package irvine.oeis.a360;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a175.A175522;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A360639 Numbers k such that k and k+2 are both A000120-perfect numbers (A175522).
 * @author Gregory Morse
 */
public class A360639 extends IntersectionSequence {

  /** Construct the sequence. */
  public A360639() {
    super(1, new A175522(), new SimpleTransformSequence(new A175522(), n -> n.subtract(2)));
  }
}
