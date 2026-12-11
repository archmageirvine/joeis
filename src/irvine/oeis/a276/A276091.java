package irvine.oeis.a276;

import irvine.oeis.a001.A001563;
import irvine.oeis.closure.DistinctAdditiveClosureSequence;

/**
 * A276091 Numbers obtained by reinterpreting base-2 representation of n in A001563-base (A276326): a(n) = Sum_{k&gt;=0} A030308(n,k)*A001563(k+1).
 * @author Gregory Morse
 */
public class A276091 extends DistinctAdditiveClosureSequence {

  /** Construct the sequence. */
  public A276091() {
    super(0, new A001563().skip());
  }
}
