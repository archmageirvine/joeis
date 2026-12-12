package irvine.oeis.a341;

import irvine.oeis.a000.A000005;
import irvine.oeis.a007.A007425;
import irvine.oeis.a007.A007426;
import irvine.oeis.a061.A061200;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A341881 Number of ordered factorizations of n into 5 factors &gt; 1.
 * @author Gregory Morse
 */
public class A341881 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A341881() {
    super(32, (n, v) -> v[0].subtract(v[1].multiply(5)).add(v[2].multiply(10))
        .subtract(v[3].multiply(10)).add(5), "",
      new A061200().skip(31), new A007426().skip(31), new A007425().skip(31), new A000005().skip(31));
  }
}
