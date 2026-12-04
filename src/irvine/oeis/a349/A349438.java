package irvine.oeis.a349;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000027;

/**
 * A349438 Dirichlet convolution of A000027 with A349348 (Dirichlet inverse of A252463), where A252463 shifts the prime factorization of odd numbers one step towards smaller primes and divides even numbers by two.
 * prime factorization of odd numbers one step towards smaller primes and divides even numbers by two.
 * @author Gregory Morse
 */
public class A349438 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A349438() {
    super(new A000027(), 1, new A349348(), 1);
  }
}
