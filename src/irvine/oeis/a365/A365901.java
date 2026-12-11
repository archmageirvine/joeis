package irvine.oeis.a365;

import irvine.oeis.base.HighlyCompositeFactorizationArray;

/**
 * A365901 Irregular triangle read by rows giving trajectory beginning with A002182(n) under recursion of x -&gt; f(x) until reaching 1, where f(x) = x/rad(x), rad(x) = A007947(x).
 * @author Gregory Morse
 */
public class A365901 extends HighlyCompositeFactorizationArray {

  /** Construct the sequence. */
  public A365901() {
    super(Mode.RADICAL_QUOTIENTS);
  }
}
