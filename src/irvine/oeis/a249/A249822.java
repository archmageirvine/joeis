package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.triangle.LambdaArray;

/**
 * A249822 Square array of permutations: A(row,col) = A078898(A246278(row,col)), read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A249822 extends LambdaArray {

  /** Construct the sequence. */
  public A249822() {
    this(new EratosthenesFactorization());
  }

  private A249822(final EratosthenesFactorization model) {
    super(1, 1, 1, -1, (r, c) -> model.sieveColumn(r, model.entry(r, Z.valueOf(c), true)));
  }
}
