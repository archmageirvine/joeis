package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.a328.A328601;
import irvine.oeis.transform.MobiusTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A318747 Number of Lyndon compositions (aperiodic necklaces of positive integers) with sum n and adjacent parts (including the last with the first part) being indivisible (either way).
 * @author Gregory Morse
 */
public class A318747 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A318747() {
    super(1, new MobiusTransformSequence(new A328601(), 0).skip(), Z.ONE::add);
  }
}
