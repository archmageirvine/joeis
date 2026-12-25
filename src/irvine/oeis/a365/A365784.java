package irvine.oeis.a365;

import irvine.oeis.Combiner;
import irvine.oeis.a126.A126706;

/**
 * A365784 a(n) = A126706(n) divided by its squarefree kernel.
 * @author Gregory Morse
 */
public class A365784 extends Combiner {

  /** Construct the sequence. */
  public A365784() {
    super(1, new A126706(), new A365783(), DIVIDE);
  }
}
