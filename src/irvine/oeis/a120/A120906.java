package irvine.oeis.a120;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A120906 Triangle read by rows: T(n,k) is the number of ternary words of length n on {0,1,2} having k drops (n&gt;=0, k&gt;=0). The drops of a ternary word on {0,1,2} are the subwords 10,20 and 21.
 * @author Gregory Morse
 */
public class A120906 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A120906() {
    super(0, 0, 3, n -> 2 * n / 3, "", "10", "20", "21");
  }
}
