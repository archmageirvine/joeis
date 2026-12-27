package irvine.oeis.a318;

import irvine.oeis.a328.A328669;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A318745 Number of Lyndon compositions (aperiodic necklaces of positive integers) with sum n and adjacent parts (including the last with the first part) being coprime.
 * @author Gregory Morse
 */
public class A318745 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A318745() {
    super(1, new A328669(), (n, v) -> n == 1 ? v : v.add(1));
  }
}
