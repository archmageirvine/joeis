package irvine.oeis.a221;

import irvine.oeis.gf.EgfSequence;

/**
 * A221159 a(n) = Sum_{i=0..n} Stirling2(n,i)*2^(3i).
 * @author Georg Fischer
 */
public class A221159 extends EgfSequence {

  /** Construct the sequence. */
  public A221159() {
    super(0, "exp(8*(exp(x)-1))");
  }
}
