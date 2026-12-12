package irvine.oeis.a213;

import irvine.oeis.a218.A218600;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213710 Number of steps to reach 0 when starting from 2^n and iterating the map x -&gt; x - (number of 1's in binary representation of x): a(n) = A071542(2^n) = A218600(n)+1.
 * @author Gregory Morse
 */
public class A213710 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A213710() {
    super(0, new A218600(), k -> k.add(1));
  }
}
