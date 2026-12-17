package irvine.oeis.a198;

import irvine.oeis.a182.A182907;
import java.util.stream.IntStream;

/**
 * A198325 Irregular triangle read by rows: T(n,k) is the number of directed paths of length k (k&gt;=1) in the rooted tree having Matula-Goebel number n (n&gt;=2).
 * @author Gregory Morse
 */
public class A198325 extends A182907 {

  /** Construct the sequence. */
  public A198325() {
    super(2, t -> histogram(1, t.nodes().flatMapToInt(v -> IntStream.rangeClosed(1, v.level()))));
  }
}
