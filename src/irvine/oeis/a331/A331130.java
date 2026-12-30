package irvine.oeis.a331;

import irvine.oeis.Combiner;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a034.A034836;

/**
 * A331130 a(n) = Sum_{i=1..n} u_3(i)*u_3(i+1), where u_3(n) = A034836(n).
 * @author Gregory Morse
 */
public class A331130 extends PartialSumSequence {

  /** Construct the sequence. */
  public A331130() {
    super(1, new Combiner(1, new A034836(), new A034836().skip(1), Combiner.MULTIPLY));
  }
}
