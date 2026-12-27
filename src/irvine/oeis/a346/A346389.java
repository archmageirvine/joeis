package irvine.oeis.a346;

import irvine.oeis.DirectSequence;
import irvine.oeis.a324.A324297;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346389 a(n) is the number of proper divisors of A324297(n) ending with 6.
 * @author Gregory Morse
 */
public class A346389 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346389() {
    super(1, new A324297(), DirectSequence.create(new A346392())::a);
  }
}
