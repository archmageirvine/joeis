package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225692 Number of Dyck paths of semilength n avoiding the pattern U^(n-1) D^(n-1).
 * @author Gregory Morse
 */
public class A225692 extends LambdaSequence {

  /** Construct the sequence. */
  public A225692() {
    super(2, n -> Functions.CATALAN.z(n).subtract(Z.valueOf(n - 1).square()).subtract(1));
  }
}
