package irvine.oeis.a292;

import irvine.oeis.transform.TupleTransformSequence;

/**
 * A292464 a(n) = A292136(n)^2 + A292137(n)^2.
 * @author Gregory Morse
 */
public class A292464 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A292464() {
    super(0, (n, s) -> s[0].square().add(s[1].square()), "",
      new A292136(), new A292137());
  }
}
