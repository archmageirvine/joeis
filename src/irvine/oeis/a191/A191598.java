package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A191598 a(1)=1. Then, if the first n terms contain all the numbers 1 to n,  a(n+1)=2*a(n), otherwise a(n+1) is the smallest number not already in the sequence.
 * @author Gregory Morse
 */
public class A191598 extends MexSequence {

  /** Construct the sequence. */
  public A191598() {
    super(1, (s, n) -> s.mex().equals(Z.valueOf(n)) ? s.previous().multiply2() : s.mex(), "1");
  }
}
