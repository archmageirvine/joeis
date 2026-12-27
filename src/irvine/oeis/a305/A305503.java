package irvine.oeis.a305;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A305503 Largest cardinality of subsets A of {0,1,...,n-1} with |A + A| &gt; |A - A|.
 * @author Gregory Morse
 */
public class A305503 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A305503() {
    super(1, "0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,9,-9,1", "1,-2,1");
  }
}
