package irvine.oeis.a356;

import irvine.math.z.Zeckendorf;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356771 a(n) is the sum of the Fibonacci numbers in common in the Zeckendorf and dual Zeckendorf representations of n.
 * @author Gregory Morse
 */
public class A356771 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356771() {
    super(0, new A001477(), n -> Zeckendorf.decode(Zeckendorf.encode(n).and(Zeckendorf.dual(n))));
  }
}
