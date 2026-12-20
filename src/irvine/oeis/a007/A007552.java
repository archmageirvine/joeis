package irvine.oeis.a007;

import irvine.oeis.a000.A000045;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A007552 Exponentiation of Fibonacci numbers.
 * @author Sean A. Irvine
 */
public class A007552 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A007552() {
    super(new A000045().skip(2));
    setOffset(1);
    super.next();
  }
}
