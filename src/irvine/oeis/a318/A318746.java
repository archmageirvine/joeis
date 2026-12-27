package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.a328.A328600;
import irvine.oeis.transform.MobiusTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A318746 Number of Lyndon compositions (aperiodic necklaces of positive integers) with sum n and successive parts (including the last with the first part) being indivisible.
 * @author Gregory Morse
 */
public class A318746 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A318746() {
    super(1, new MobiusTransformSequence(new A328600(), 0).skip(), Z.ONE::add);
  }
}
