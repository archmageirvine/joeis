package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.triangle.LambdaArray;

/**
 * A249821 Square array of permutations: A(row,col) = A246277(A083221(row,col)), read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ... .
 * A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ... .
 * @author Gregory Morse
 */
public class A249821 extends LambdaArray {

  /** Construct the sequence. */
  public A249821() {
    this(new EratosthenesFactorization());
  }

  private A249821(final EratosthenesFactorization model) {
    super(1, 1, 1, -1, (r, c) -> model.column(model.entry(r, Z.valueOf(c), false), true));
  }
}
