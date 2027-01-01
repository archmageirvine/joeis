package irvine.oeis.a275;

import irvine.oeis.a007.A007814;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275832 Size of the cycle containing element 1 in finite permutations listed in tables A060117 &amp; A060118: a(n) = A007814(A275725(n)).
 * @author Gregory Morse
 */
public class A275832 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275832() {
    super(0, new A007814(), new A275725());
  }
}
