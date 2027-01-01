package irvine.oeis.a108;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;

/**
 * A108473 Numbers n such that 4*prime(n)+prime(n+1) is composite.
 * @author Gregory Morse
 */
public class A108473 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A108473() {
    super(1, 1, new Combiner(new A000040(), new A000040().skip(), (p, q) -> p.multiply(4).add(q)), v -> !v.isProbablePrime());
  }
}
