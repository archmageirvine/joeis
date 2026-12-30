package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;
import irvine.oeis.a057.A057162;

/**
 * A125980 Signature-permutation of a Catalan automorphism: A057163-conjugate of A125976.
 * @author Gregory Morse
 */
public class A125980 extends A014486 {

  @Override
  public Z next() {
    return Functions.GLOBAL_CATALAN_RANK.z(A057162.reflectBinTree(A125974.transform(A057162.reflectBinTree(super.next()))));
  }
}
