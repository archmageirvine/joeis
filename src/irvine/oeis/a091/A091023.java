package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A091023 a(1)=1; for n &gt;= 2, set a(n)=m, where n is the smallest unassigned index with exactly m-1 unassigned indices still remaining between m and m-1.
 * @author Gregory Morse
 */
public class A091023 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A091023() {
    super(1, new A091263(), Z.ONE);
  }
}
