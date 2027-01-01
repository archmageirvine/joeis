package irvine.oeis.a089;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A089057 n! divided by prime whose index is the integer part of log(n).
 * @author Gregory Morse
 */
public class A089057 extends LambdaSequence {

  /** Construct the sequence. */
  public A089057() {
    super(3, n -> Functions.FACTORIAL.z(n).divide(Functions.PRIME.z(CR.valueOf(n).log().floor())));
  }
}
