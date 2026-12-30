package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;
import irvine.oeis.a057.A057162;

/**
 * A125977 Signature-permutation of a Catalan automorphism: composition of A057163 and A125976.
 * @author Gregory Morse
 */
public class A125977 extends A014486 {

  @Override
  public Z next() {
    return Functions.GLOBAL_CATALAN_RANK.z(A057162.reflectBinTree(A125974.transform(super.next())));
  }
}
