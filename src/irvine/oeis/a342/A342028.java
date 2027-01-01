package irvine.oeis.a342;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a130.A130091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342028 Numbers k such that k and k+1 both have mutually distinct exponents in their prime factorization (A130091).
 * @author Gregory Morse
 */
public class A342028 extends IntersectionSequence {

  /** Construct the sequence. */
  public A342028() {
    super(1, new A130091(), new SimpleTransformSequence(new A130091(), n -> n.subtract(1)));
  }
}
