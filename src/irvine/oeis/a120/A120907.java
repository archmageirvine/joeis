package irvine.oeis.a120;

import irvine.oeis.triangle.BoundedColumnGeneratingFunctionTriangle;

/**
 * A120907 Triangle read by rows: T(n,k) is the number of ternary words of length n on {0,1,2} having sum of the lengths of the drops equal to k (n&gt;=0, k&gt;=0). The drops of a ternary word on {0,1,2} are the subwords 10,20 and 21, their lengths being the differences 1, 2 and 1, respectively.
 * @author Gregory Morse
 */
public class A120907 extends BoundedColumnGeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A120907() {
    super(new long[] {1}, new long[] {1, -3, 0, 3, -2, -1, -1, 2, -1}, n -> 2 * (n / 2));
  }
}
